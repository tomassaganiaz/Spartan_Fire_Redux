$modelsDir = "C:\Users\tomiz\Downloads\SpartanFire_Redux\SpartanFireRLCraft-InF-1.7.1\src\main\resources\assets\spartanfire\models\item"

# Delete old ones
Get-ChildItem $modelsDir -Filter "*dragonsteel*" | Remove-Item -Force

# Map: 1.18 texture weapon name → [1.12.2 api weapon, parent model]
$map = @{
    "battle_hammer" = @("hammer", "hammer")
    "tomahawk" = @("throwing_axe", "throwing_axe")
    "flanged_mace" = @("mace", "mace")
    "parrying_dagger" = @("parrying_dagger", "parrying_dagger")
    "heavy_crossbow_standby" = @("crossbow", "crossbow")
    "heavy_crossbow_loaded" = @("crossbow_loaded", "crossbow_loaded")
    "heavy_crossbow_pulling_0" = @("crossbow_pulling_0", "crossbow_pulling_0")
    "heavy_crossbow_pulling_1" = @("crossbow_pulling_1", "crossbow_pulling_1")
    "heavy_crossbow_pulling_2" = @("crossbow_pulling_2", "crossbow_pulling_2")
    "longbow_standby" = @("longbow", "longbow")
    "longbow_pulling_0" = @("longbow_pulling_0", "longbow_pulling_0")
    "longbow_pulling_1" = @("longbow_pulling_1", "longbow_pulling_1")
    "longbow_pulling_2" = @("longbow_pulling_2", "longbow_pulling_2")
}

# Standard weapons (same name in both versions)
$standard = @("battleaxe","boomerang","dagger","glaive","greatsword","halberd",
              "javelin","katana","lance","longsword","pike","quarterstaff",
              "rapier","saber","scythe","spear","throwing_knife","warhammer")

$materials = @("fire","ice","lightning")
$count = 0

# Mapped weapons
foreach ($entry in $map.GetEnumerator()) {
    $w18 = $entry.Key
    $w12 = $entry.Value[0]
    $parent = $entry.Value[1]
    
    foreach ($mat in $materials) {
        $texName = "${mat}_dragonsteel_$w18"
        $modelName = "${w12}_${mat}_dragonsteel"
        
        $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/$texName`"`n`t},`n`t`"parent`": `"spartanweaponry:item/${parent}_wood`"`n}"
        $path = Join-Path $modelsDir "$modelName.json"
        Set-Content -Path $path -Value $json
        $count++
    }
}

# Standard weapons
foreach ($w in $standard) {
    foreach ($mat in $materials) {
        $texName = "${mat}_dragonsteel_$w"
        $modelName = "${w}_${mat}_dragonsteel"
        
        $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/$texName`"`n`t},`n`t`"parent`": `"spartanweaponry:item/${w}_wood`"`n}"
        $path = Join-Path $modelsDir "$modelName.json"
        Set-Content -Path $path -Value $json
        $count++
    }
}

# Crossbow: also need the base standby model + firing variant  
foreach ($mat in $materials) {
    # Base crossbow model uses standby texture
    $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/${mat}_dragonsteel_heavy_crossbow_standby`"`n`t},`n`t`"parent`": `"spartanweaponry:item/crossbow_wood`"`n}"
    $path = Join-Path $modelsDir "crossbow_${mat}_dragonsteel.json"
    if (-not (Test-Path $path)) { Set-Content -Path $path -Value $json; $count++ }
    
    # Firing variant = standby texture with crossbow_firing parent
    $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/${mat}_dragonsteel_heavy_crossbow_standby`"`n`t},`n`t`"parent`": `"spartanweaponry:item/crossbow_wood_firing`"`n}"
    $path = Join-Path $modelsDir "crossbow_firing_${mat}_dragonsteel.json"
    Set-Content -Path $path -Value $json; $count++
    
    # Longbow base uses standby texture
    $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/${mat}_dragonsteel_longbow_standby`"`n`t},`n`t`"parent`": `"spartanweaponry:item/longbow_wood`"`n}"
    $path = Join-Path $modelsDir "longbow_${mat}_dragonsteel.json"
    if (-not (Test-Path $path)) { Set-Content -Path $path -Value $json; $count++ }
}

Write-Host "Generated $count JSONs"
