// 1. Önce galeriye gitme ve izini yöneten nesneleri tanımlıyoruz
private lateinit var permissionLauncher: ActivityResultLauncher<String>
private lateinit var activityResultLauncher: ActivityResultLauncher<Intent>

// 2. onCreate veya onViewCreated içinde bunları kaydediyoruz (Register)
private fun registerLaunchers() {
    
    // GALERİDEN DÖNEN SONUCU YAKALAYAN LAUNCHER
    activityResultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == AppCompatActivity.RESULT_OK) {
            val intentFromResult = result.data
            if (intentFromResult != null) {
                val imageData = intentFromResult.data // Seçilen resmin URI'si
                try {
                    // Buraya az önce öğrendiğin Bitmap'e çevirme kodlarını yazarsın
                    binding.imageView.setImageURI(imageData)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    // İZİN İSTEME SONUCUNU YAKALAYAN LAUNCHER
    permissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            // İzin verildi, galeriye gidebiliriz
            val intentToGallery = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            activityResultLauncher.launch(intentToGallery)
        } else {
            // İzin reddedildi
            Toast.makeText(requireContext(), "İzin verilmedi, galeriye ulaşılamıyor!", Toast.LENGTH_LONG).show()
        }
    }
}

// 3. BUTONA BASILDIĞINDA ÇALIŞACAK ANA MANTIK
fun selectImage() {
    val permission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    if (ContextCompat.checkSelfPermission(requireContext(), permission) != PackageManager.PERMISSION_GRANTED) {
        if (ActivityCompat.shouldShowRequestPermissionRationale(requireActivity(), permission)) {
            // Snackbar ile açıklama yap ve izin iste
            Snackbar.make(binding.root, "Galeriye gitmek için izin lazım kanka!", Snackbar.LENGTH_INDEFINITE).setAction("İzin Ver") {
                permissionLauncher.launch(permission)
            }.show()
        } else {
            // İlk kez soruluyor veya kalıcı reddedildi
            permissionLauncher.launch(permission)
        }
    } else {
        // İzin zaten var
        val intentToGallery = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        activityResultLauncher.launch(intentToGallery)
    }
}
