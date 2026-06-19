$modelsDir = "C:\Users\tomiz\Downloads\SpartanFire_Redux\SpartanFireRLCraft-InF-1.7.1\src\main\resources\assets\spartanfire\models\item"

# Remove old ones
Get-ChildItem $modelsDir -Filter "*dragonsteel*" | Remove-Item -Force

# 1.18 texture weapon → 1.12.2 api weapon mapping  
$map = @{
    "battle_hammer" = "hammer"
    "tomahawk" = "throwing_axe"
    "flanged_mace" = "mace"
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
    "parrying_dagger" = "parrying_dagger"
}

$count = 0
foreach ($entry in $map.GetEnumerator()) {
    $weapon18 = $entry.Key
    $weapon12 = $entry.Value
    foreach ($mat in @("fire","ice","lightning")) {
        $texName = "${mat}_dragonsteel_$weapon18"
        $modelName = "${weapon12}_${mat}_dragonsteel"
        $parent = "${weapon12}_wood"
        
        $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/$texName`"`n`t},`n`t`"parent`": `"spartanweaponry:item/$parent`"`n}"
        $path = Join-Path $modelsDir "$modelName.json"
        Set-Content -Path $path -Value $json
        $count++
    }
}

# Standard weapons (same name in both versions)
$standard = @("battleaxe","boomerang","dagger","glaive","greatsword","halberd",
              "javelin","katana","lance","longsword","pike","quarterstaff",
              "rapier","saber","scythe","spear","throwing_knife","warhammer")

foreach ($w in $standard) {
    foreach ($mat in @("fire","ice","lightning")) {
        $texName = "${mat}_dragonsteel_$w"
        $modelName = "${w}_${mat}_dragonsteel"
        
        $json = "{`n`t`"textures`": {`n`t`t`"layer0`": `"spartanfire:items/$texName`"`n`t},`n`t`"parent`": `"spartanweaponry:item/${w}_wood`"`n}"
        $path = Join-Path $modelsDir "$modelName.json"
        Set-Content -Path $path -Value $json
        $count++
    }
}

Write-Host "Done: $count JSONs"
