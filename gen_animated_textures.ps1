Add-Type -AssemblyName System.Drawing

$texturesDir = "C:\Users\tomiz\Downloads\SpartanFire_Redux\SpartanFireRLCraft-InF-1.7.1\src\main\resources\assets\spartanfire\textures\items"

$dragonColor = @{
    R = @(1.2, 0.0, 0.0, 0.0, 0.0)
    G = @(0.0, 0.9, 0.0, 0.0, 0.0)
    B = @(0.0, 0.0, 0.5, 0.0, 0.0)
}

$fireColor = @{
    R = @(1.5, 0.0, 0.0, 0.0, 0.0)
    G = @(0.0, 0.6, 0.0, 0.0, 0.0)
    B = @(0.0, 0.0, 0.1, 0.0, 0.0)
}

$iceColor = @{
    R = @(0.2, 0.0, 0.0, 0.0, 0.0)
    G = @(0.0, 1.0, 0.0, 0.0, 0.0)
    B = @(0.0, 0.0, 2.0, 0.0, 0.0)
}

function Apply-ColorMatrix($image, $matrix) {
    $bmp = New-Object System.Drawing.Bitmap($image.Width, $image.Height)
    $ia = New-Object System.Drawing.Imaging.ImageAttributes
    $cm = New-Object System.Drawing.Imaging.ColorMatrix
    $cm.Matrix00 = $matrix.R[0]; $cm.Matrix01 = $matrix.R[1]; $cm.Matrix02 = $matrix.R[2]; $cm.Matrix03 = $matrix.R[3]; $cm.Matrix04 = $matrix.R[4]
    $cm.Matrix10 = $matrix.G[0]; $cm.Matrix11 = $matrix.G[1]; $cm.Matrix12 = $matrix.G[2]; $cm.Matrix13 = $matrix.G[3]; $cm.Matrix14 = $matrix.G[4]
    $cm.Matrix20 = $matrix.B[0]; $cm.Matrix21 = $matrix.B[1]; $cm.Matrix22 = $matrix.B[2]; $cm.Matrix23 = $matrix.B[3]; $cm.Matrix24 = $matrix.B[4]
    $cm.Matrix33 = 1.0; $cm.Matrix44 = 1.0
    $ia.SetColorMatrix($cm)
    $g = [System.Drawing.Graphics]::FromImage($bmp)
    $g.DrawImage($image, (New-Object System.Drawing.Rectangle(0, 0, $bmp.Width, $bmp.Height)), 0, 0, $image.Width, $image.Height, [System.Drawing.GraphicsUnit]::Pixel, $ia)
    $g.Dispose()
    $ia.Dispose()
    return $bmp
}

$count = 0

function Convert-SingleToSprite($lightningFile, $targetPath, $colorMatrix) {
    $targetImg = [System.Drawing.Image]::FromFile($targetPath)
    $isSingle = $targetImg.Width -eq $targetImg.Height
    $targetImg.Dispose()
    if ($isSingle) {
        $source = [System.Drawing.Image]::FromFile($lightningFile)
        $result = Apply-ColorMatrix $source $colorMatrix
        $result.Save($targetPath, [System.Drawing.Imaging.ImageFormat]::Png)
        $source.Dispose()
        $result.Dispose()
        return $true
    }
    return $false
}

Get-ChildItem $texturesDir -Filter "*_lightning_dragon*.png" | ForEach-Object {
    $lightningFile = $_.FullName
    $img = [System.Drawing.Image]::FromFile($lightningFile)
    $isSprite = $img.Height -gt $img.Width
    $img.Dispose()
    
    if ($isSprite) {
        $baseName = $_.Name -replace "_lightning_dragon", ""
        
        # Base dragon (brown)
        $dragonName = $_.Name -replace "lightning_dragon", "dragon"
        $dragonPath = Join-Path $texturesDir $dragonName
        if ((Test-Path $dragonPath) -and (Convert-SingleToSprite $lightningFile $dragonPath $dragonColor)) {
            Write-Host "dragon: $dragonName"; $count++
        }
        
        # Fire
        $fireName = $_.Name -replace "lightning_dragon", "fire_dragon"
        $firePath = Join-Path $texturesDir $fireName
        if ((Test-Path $firePath) -and (Convert-SingleToSprite $lightningFile $firePath $fireColor)) {
            Write-Host "fire: $fireName"; $count++
        }
        
        # Ice
        $iceName = $_.Name -replace "lightning_dragon", "ice_dragon"
        $icePath = Join-Path $texturesDir $iceName
        if ((Test-Path $icePath) -and (Convert-SingleToSprite $lightningFile $icePath $iceColor)) {
            Write-Host "ice: $iceName"; $count++
        }
    }
}

Write-Host "Done! Created $count sprite sheets."
