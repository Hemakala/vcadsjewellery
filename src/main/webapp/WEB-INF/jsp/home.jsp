<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Image Gallery</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        /* Add your CSS styles here */
        body {
            display: flex;
            flex-direction: column;
            min-height: 100vh;
            margin: 0;
        }

        .container {
            flex: 1;
        }

        footer {
            background-color: #f8f9fa;
            padding: 20px 0;
            text-align: center;
        }

        .image-container {
            padding: 15px;
            position: relative;
            overflow: hidden;
            height: 200px; /* Set a fixed height for image containers */
            width: 100%; /* Make sure image containers take full width */
            max-width: 200px; /* Set a maximum width for uniformity */
        }

        .image-container img {
            object-fit: cover; /* This will ensure the image covers the entire container */
            height: 100%; /* Make the image fill the container's height */
            width: 100%; /* Make the image fill the container's width */
            display: block;
            margin: 0 auto;
        }

        .footer {
            margin-top: 20px;
        }

        .social-icon img {
            width: 24px;
            height: 24px;
            margin: 0 10px;
        }

        footer div {
            margin-bottom: 10px;
        }
    </style>
</head>
<body onload="fetchImages()">

<div class="container">
    <h1 class="text-center my-4">Image Gallery</h1>
    <div class="row" id="imageGallery"></div>
</div>

<!-- Modal -->
<div class="modal fade" id="imageModal" tabindex="-1" aria-labelledby="imageModalLabel" aria-hidden="true">
  <div class="modal-dialog modal-dialog-centered">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="imageModalLabel">Image Preview</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body text-center">
        <img id="modalImage" src="" class="img-fluid" alt="Selected Image">
      </div>
    </div>
  </div>
</div>

<footer>
    <div class="container-fluid">
        <div class="row justify-content-center footer">
            <div class="col-xxl-3 col-xl-3 col-lg-3 col-md-4 col-sm-6 col-8">
                <img src="../assets/images/vcadjewel_mainlogo.png" class="img-fluid" alt="...">
            </div>
        </div>
        <div class="row justify-content-center footer2">
            <div class="col-xxl-3 col-xl-3 col-lg-3 col-md-4 col-sm-6 col-7">
                <div class="social-icon">
                    <a href="" target="_blank"><img src="../assets/icons/facebook.svg" alt="fb"></a>
                </div>
                <div class="social-icon">
                    <a href="https://www.instagram.com/vcadjewels/" target="_blank"><img src="../assets/icons/instagram.svg" alt="instagram"></a>
                </div>
                <div class="social-icon">
                    <a href="https://wa.me/+918015774090" target="_blank"><img src="../assets/icons/whatsapp.svg" alt="whatsapp"></a>
                </div>
            </div>
        </div>
        <div class="row justify-content-center footer3">
            <div class="col-xxl-2 col-xl-3 col-lg-3 col-md-4 col-sm-12 col-12">
                <div>
                    <img src="../assets/icons/phone.svg" alt="Contact: "><span>&nbsp;+91 9514773030</span>
                </div>
            </div>
            <div class="col-xxl-2 col-xl-3 col-lg-3 col-md-4 col-sm-12 col-12">
                <div>
                    <img src="../assets/icons/mail.svg" alt="mail: ">&nbsp;<span>vcadjewels@gmail.com</span>
                </div>
            </div>
            <div class="col-xxl-2 col-xl-3 col-lg-3 col-md-4 col-sm-12 col-12">
                <div>
                    <img src="../assets/icons/company.svg" alt="Company: "><span>&nbsp;Coimbatore, TamilNadu</span>
                </div>
            </div>
        </div>
    </div>
</footer>

<script>
    function fetchImages() {
        fetch('/api/images')
            .then(response => response.json())
            .then(data => {
                const gallery = document.getElementById('imageGallery');
                data.slice(1).forEach(url => {  // Skip the first image by using slice(1)
                    const col = document.createElement('div');
                    col.className = 'col-md-3 image-container';
                    const img = document.createElement('img');
                    img.src = url;
                    img.className = 'img-fluid rounded';
                    img.onclick = () => showImageModal(url);
                    col.appendChild(img);
                    gallery.appendChild(col);
                });
            })
            .catch(error => console.error('Error fetching images:', error));
    }

    function showImageModal(url) {
        const modal = new bootstrap.Modal(document.getElementById('imageModal'));
        const modalImage = document.getElementById('modalImage');
        modalImage.src = url;
        modal.show();
    }
</script>

<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.9.3/dist/umd/popper.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/5.0.2/js/bootstrap.min.js"></script>

</body>
</html>
