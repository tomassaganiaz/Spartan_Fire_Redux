$texturesDir = "C:\Users\tomiz\Downloads\SpartanFire_Redux\SpartanFireRLCraft-InF-1.7.1\src\main\resources\assets\spartanfire\textures\items"
$modelsDir = "C:\Users\tomiz\Downloads\SpartanFire_Redux\SpartanFireRLCraft-InF-1.7.1\src\main\resources\assets\spartanfire\models\item"

# Remove old dragonsteel JSONs
Get-ChildItem $modelsDir -Filter "*_dragonsteel*" | Remove-Item -Force

# 1.18 weapon → 1.12.2 API weapon type mapping
$weaponMap = @{
    "battle_hammer" = "hammer"
    "tomahawk" = "throwing_axe"
    "flanged_mace" = "mace"
    "heavy_crossbow" = "crossbow"
    "longbow" = "longbow"
    "parrying_dagger" = "parrying_dagger"
}

$parentMap = @{
    "hammer_wood" = "hammer"
    "mace_wood" = "mace"
    "throwing_axe_wood" = "throwing_axe"
    "crossbow_wood" = "crossbow"
    "crossbow_wood_loaded" = "crossbow_loaded"
    "crossbow_wood_pulling_0" = "crossbow_pulling_0"
    "crossbow_wood_pulling_1" = "crossbow_pulling_1"
    "crossbow_wood_pulling_2" = "crossbow_pulling_2"
    "longbow_wood" = "longbow"
    "longbow_wood_pulling_0" = "longbow_pulling_0"
    "longbow_wood_pulling_1" = "longbow_pulling_1"
    "longbow_wood_pulling_2" = "longbow_pulling_2"
    "parrying_dagger_wood" = "parrying_dagger"
}

# Crossbow/longbow variant mapping
$variantMap = @{
    "heavy_crossbow_standby" = "crossbow"
    "heavy_crossbow_firing" = "crossbow_firing"
    "heavy_crossbow_loaded" = "crossbow_loaded"
    "heavy_crossbow_pulling_0" = "crossbow_pulling_0"
    "heavy_crossbow_pulling_1" = "crossbow_pulling_1"
    "heavy_crossbow_pulling_2" = "crossbow_pulling_2"
    "longbow_standby" = "longbow"
    "longbow_pulling_0" = "longbow_pulling_0"
    "longbow_pulling_1" = "longbow_pulling_1"
    "longbow_pulling_2" = "longbow_pulling_2"
}

$count = 0
$seen = @{}

Get-ChildItem $texturesDir -Filter "*_dragonsteel_*.png" | ForEach-Object {
    $texName = $_.BaseName
    
    if ($texName -match "^(fire|ice|lightning)_dragonsteel_(.+)$") {
        $material = $matches[1]
        $weapon18 = $matches[2]
        
        # Map 1.18 weapon to 1.12.2 API type
        $apiWeapon = $weapon18
        foreach ($k in $weaponMap.Keys) {
            if ($weapon18.StartsWith($k)) {
                $apiWeapon = $weapon18 -replace "^$k", $weaponMap[$k]
                break
            }
        }
        
        # Case 1: Variant weapon (crossbow_loaded, longbow_pulling_0, etc)
        if ($variantMap.ContainsKey($weapon18)) {
            $variant = $variantMap[$weapon18]
            $modelName = "${variant}_${material}_dragonsteel"
            $parent = "${variant}_wood"
        }
        # Case 2: Standard weapon
        else {
            $apiType = $weaponMap.ContainsKey($weapon18) ? $weaponMap[$weapon18] : $weapon18
            $modelName = "${apiType}_${material}_dragonsteel"
            $parent = "${apiType}_wood"
        }
        
        $jsonPath = Join-Path $modelsDir "$modelName.json"
        
        if (-not $seen.ContainsKey($modelName)) {
            $seen[$modelName] = @()
        }
        $seen[$modelName] += $texName
    }
}

# Generate JSONs (one per unique model name, using the first texture found)
foreach ($modelName in $seen.Keys) {
    $texNames = $seen[$modelName]
    $texName = $texNames[0]
    
    # Determine parent
    if ($modelName -match "^(.+?)_(fire|ice|lightning)_dragonsteel$") {
        $apiType = $matches[1]
        $material = $matches[2]
        $parent = "${apiType}_wood"
    } elseif ($modelName -match "^(.+?)_(fire|ice|lightning)_dragonsteel$") {
        $apiType = $matches[1]
        $parent = "${apiType}_wood"
    }
    
    # Extract parent from modelName
    $parts = $modelName -split "_"
    if ($parts.Count -ge 3) {
        # e.g., "crossbow_loaded_fire_dragonsteel"
        $apiType = ($parts[0..($parts.Count-3)] -join "_")
        $parent = "${apiType}_wood"
    }
    
    $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/$texName`"`n`t},`n`t`"parent`": `"spartanweaponry:item/$parent`"`n}"
    $jsonPath = Join-Path $modelsDir "$modelName.json"
    Set-Content -Path $jsonPath -Value $json
    $count++
}

# Also create the missing conventional weapon type JSONs  
# For each dragonsteel material and each standard weapon, create the base model
# I'll handle this when registering in EnumMaterial

Write-Host "Generated $count unique dragonsteel JSONs"
$seen.Keys | Sort-Object
