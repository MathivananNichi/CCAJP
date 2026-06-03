package com.example.ccajc.ui.screens.login.components

import android.Manifest
import android.content.pm.PackageManager
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.checkSelfPermission
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import com.example.ccajc.R
import com.example.ccajc.ui.components.CustomOutlinedButton
import com.example.ccajc.ui.design_system.AppTextStyles
import com.example.ccajc.ui.routes.AppRoutes
import com.example.ccajc.ui.theme.AppColors
import com.google.mlkit.vision.barcode.BarcodeScanner
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage


@Composable
fun RightPanel(modifier: Modifier, navController: NavController) {
    val context = LocalContext.current

    var isTapped by remember { mutableStateOf(false) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            navController.navigate(AppRoutes.WORKORDERSCREEN)
            //            isTapped = true
        } else {
            // Permission Denied
        }
    }

    Box(
        modifier = modifier
            .padding(56.dp)
    ) {

        Column {
            Text(
                stringResource(R.string.signIn),
                style = AppTextStyles.style12SemiBoldInkTertiary.copy(
                    letterSpacing = 0.5.sp
                )
            )
            Spacer(modifier = Modifier.height(30.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .dottedBorder()
                    .fillMaxSize()
                    .background(
                        color = AppColors.SurfaceSecondary,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable {
                        val temp = checkSelfPermission(
                            context,
                            Manifest.permission.CAMERA
                        ) == PackageManager.PERMISSION_GRANTED
                        if (!temp) {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        } else {
                            navController.navigate(AppRoutes.WORKORDERSCREEN)
                        }
                    }
            ) {
                if (isTapped)
                    QrScannerScreen(
                        onQrCodeScanned = {
                            isTapped = false
                            Log.d("QR", it)
                        }
                    )
                else
                    QrScannerCard()

            }
            OrDivider()
//            Spacer(modifier = Modifier.weight(1f))
            BottomButton()
        }
    }
}

@Composable
fun QrScannerCard() {
    val infiniteTransition = rememberInfiniteTransition(
        label = ""
    )

    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1500
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Default.QrCodeScanner,
            contentDescription = null,
            tint = AppColors.Ink,
            modifier = Modifier
                .size(150.dp)
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                }
        )
        Text(
            stringResource(R.string.scanYourBadge),
            style = AppTextStyles.TextStyleBlack22

        )
        Text(
            stringResource(R.string.tapToSimulateBadgeScan),
            style = AppTextStyles.style14MediumBlocked

        )
    }
}

@Composable
fun OrDivider() {
    Row(
        modifier = Modifier.padding(vertical = 30.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f), thickness = 0.5.dp
        )
        Text(

            stringResource(R.string.or),
            style = AppTextStyles.style12SemiBoldInkTertiary.copy(
                letterSpacing = 0.5.sp
            )
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f), thickness = 0.5.dp
        )
    }
}

@Composable
fun BottomButton() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        CustomOutlinedButton(
            onClick = {}, icon = {
                Icon(Icons.Default.PersonOutline, contentDescription = null)
            }, title = stringResource(R.string.employeeID), modifier = Modifier.weight(1f)
        )
        CustomOutlinedButton(
            onClick = {}, icon = {
                Icon(Icons.Default.LockOpen, contentDescription = null)
            }, title = stringResource(R.string.pinCode), modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun QrScannerScreen(
    onQrCodeScanned: (String) -> Unit
) {

    val lifecycleOwner = LocalLifecycleOwner.current

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { ctx ->
            PreviewView(ctx).apply {

                val cameraProviderFuture =
                    ProcessCameraProvider.getInstance(ctx)

                cameraProviderFuture.addListener({

                    val cameraProvider =
                        cameraProviderFuture.get()

                    val preview = Preview.Builder().build()

                    preview.surfaceProvider =
                        surfaceProvider

                    val barcodeScanner =
                        BarcodeScanning.getClient()

                    val imageAnalyzer = ImageAnalysis.Builder()
                        .build()
                        .also {

                            it.setAnalyzer(
                                ContextCompat.getMainExecutor(ctx)
                            ) { imageProxy ->
                                processImageProxy(
                                    barcodeScanner,
                                    imageProxy,
                                    onQrCodeScanned
                                )
                            }
                        }

                    val cameraSelector =
                        CameraSelector.DEFAULT_BACK_CAMERA

                    cameraProvider.unbindAll()

                    cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview,
                        imageAnalyzer
                    )

                }, ContextCompat.getMainExecutor(ctx))
            }
        }
    )
}

@OptIn(ExperimentalGetImage::class)
private fun processImageProxy(
    scanner: BarcodeScanner,
    imageProxy: ImageProxy,
    onQrCodeScanned: (String) -> Unit
) {

    val mediaImage = imageProxy.image

    if (mediaImage != null) {

        val image = InputImage.fromMediaImage(
            mediaImage,
            imageProxy.imageInfo.rotationDegrees
        )

        scanner.process(image)
            .addOnSuccessListener { barcodes ->

                barcodes.firstOrNull()?.rawValue?.let {

                    onQrCodeScanned(it)
                }
            }
            .addOnCompleteListener {
                imageProxy.close()
            }

    } else {
        imageProxy.close()
    }
}