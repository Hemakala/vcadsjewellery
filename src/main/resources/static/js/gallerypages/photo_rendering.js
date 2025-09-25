const URL = "../api/images/photo_rendering";
const methodType = "POST";

let image_div = document.getElementById('images_div');
let selected_image = document.getElementById('selected_image')

window.onload = (event) => {
	console.log("Event: ", event)
	fetchPhotoRenderingDetails();
}

function fetchPhotoRenderingDetails() {
	let xhr = new XMLHttpRequest();
	xhr.open(methodType, URL, true)
	xhr.onload = () => {
		if (xhr.status === 200) {
			console.log("Got success response")
			let imagesDetails = JSON.parse(xhr.responseText);
			console.log("Images: ", imagesDetails)
			appendImages(imagesDetails);
		} else {
			console.log("Got Fail response")
		}
	};
	xhr.send();
}

function appendImages(imagesDetails) {

	imagesDetails.forEach(imageDetails => {
		const binaryString = atob(imageDetails.fileData); // 'atob' function decodes a Base64-encoded string into a binary string
		const len = binaryString.length; //gets length of decoded string.
		const bytes = new Uint8Array(len); // configuring 'bytes' variable as 'Uint8Array' typed array.
		for (let i = 0; i < len; i++) {
			bytes[i] = binaryString.charCodeAt(i); //for loop iterates over the binary string, extracting each character’s ASCII code with binaryString.charCodeAt(i). This code represents each byte in the file data, which is then stored in the corresponding index of bytes.
		}
		const fileBlob = new Blob([bytes], { type: imageDetails.fileType }); // Create a Blob from binary data with the correct MIME type*/
		console.log("Blob Data: ", fileBlob);

		//if you haven't encoded it backend then initiliaze the byte array data directly into Blob'
		/*const binaryData = new Uint8Array(file.fileData); // Ensure `fileData` is in byte array format
		const fileBlob = new Blob([binaryData], { type: file.fileType });*/


		const fileUrl = window.URL.createObjectURL(fileBlob);

		// Display based on file type
		//const fileElement = document.createElement('div');
		if (imageDetails.fileType.startsWith('image/')) { // Display image
			const col = document.createElement('div');
			col.className = 'col-xxl-2 col-xl-2 col-lg-2 col-md-3 col-sm-6 col-6 image-container';
			const img = document.createElement('img');
			img.src = fileUrl;
			img.className = 'img-fluid rounded vcad_gallery_img';
			img.onclick = () => showImageModal(fileUrl);
			col.appendChild(img);
			image_div.appendChild(col);
		}

	})

}

/**function fetch_digital_sculpting_images() {
	let xhr = new XMLHttpRequest();
	xhr.open('POST', '../api/images/photo_rendering', true)
	xhr.onload = () => {
		if (xhr.status === 200) {
			console.log("Got success response")
			console.log("")
			let images = JSON.parse(xhr.responseText);
			console.log("Images: ", images)
			append_images(images);
		} else {
			console.log("Got Fail response")
		}
	};
	xhr.send();
}

function append_images(images) {
	images.slice(1).forEach(url => {
		const col = document.createElement('div');
		col.className = 'col-xxl-2 col-xl-2 col-lg-2 col-md-3 col-sm-6 col-6 image-container';
		const img = document.createElement('img');
		img.src = url;
		img.className = 'img-fluid rounded vcad_gallery_img';
		img.onclick = () => showImageModal(url);
		col.appendChild(img);
		image_div.appendChild(col);
	});
}
  */
  
function showImageModal(url) {
	const modal = new bootstrap.Modal(selected_image);
	const modalImage = document.getElementById('modalImage');
	modalImage.src = url;
	modal.show();
}
