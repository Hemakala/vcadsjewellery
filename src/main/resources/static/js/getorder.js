var fullName = document.getElementById('full_name');
var companyName = document.getElementById('company_name');
var emailAddress = document.getElementById('email_address');
var jewelleryDesignChecked = document.getElementById('jewellery_design_chk_box');
var CADModelingChecked = document.getElementById('3D_CAD_modeling_Chk_Box');
var digitalSculptingChecked = document.getElementById('digital_sculpting_chk_box');
var photoVideoRenderingChecked = document.getElementById('photo_video_rendering_chk_box');
var detailedDescription = document.getElementById('detailedDiscription');
var attachments = document.getElementById('attachments');
var showSuggestion = document.getElementById("showSuggestion");
var customerDetailsForm = document.getElementById('customer_details');

const SUPPORT_FILE_FORMAT = ['jpeg', 'jpg', 'pdf', 'zip'];
const FILE_SIZE_ERROR = "Some of the files you have uploaded are larger than 2MB. Please check within 2 MB and re-upload";
const FILE_FORMAT_ERROR = `Some of the files you uploaded are missing in format. Upload the file in this specific format (${SUPPORT_FILE_FORMAT})`;

/**
	Bootstrap "Toast" initialization code
 */
var toastBody = document.getElementById('toast_body');
const toastLiveExample = document.getElementById('liveToast')
const toast = new bootstrap.Toast(toastLiveExample)

/**
	Bootstrap "ToolTip" initialization code
 */
const tooltipTriggerList = document.querySelectorAll('[data-bs-toggle="tooltip"]')
const tooltipList = [...tooltipTriggerList].map(tooltipTriggerEl => new bootstrap.Tooltip(tooltipTriggerEl))

document.addEventListener('DOMContentLoaded', function() {
	console.log('DOM fully loaded and ready for manipulation');
	var form = document.querySelector('form');
	form.addEventListener('submit', function(e) {
		e.preventDefault();
		let isValidateFiles = (attachments.files.length > 0) ? validateAttachments() : true;
		if (!isValidateFiles) {
			return;
		}
		submitFormValue();
	});
});

/**
 */
function validateAttachments() {
	console.log("Attachments: " + attachments.files)
	for (let attachment of attachments.files) {
		console.log("attachment: " + attachment);
		console.log("attachment.files.size :" + attachment.size);
		if (attachment.size <= '10000000') {
			const dotIndex = attachment.name.lastIndexOf('.');
			const extension = attachment.name.substring(dotIndex + 1);
			console.log("attachment.files.name.substring(dotIndex + 1):" + attachment.name.substring(dotIndex + 1))
			if (!SUPPORT_FILE_FORMAT.includes(extension)) {
				console.log("File format is matched");
				showToast(FILE_FORMAT_ERROR)
				return false;
			}
		} else {
			showToast("Some of your files size is exceeds");
			console.log(FILE_FORMAT_ERROR);
			return false;
		}
	}
	return true;
}

/**
 */
submitFormValue = () => {
	// Log or process the form values as needed
	console.log("Jewellery Design Checked: " + jewelleryDesignChecked.checked);
	console.log("3D CAD Modeling Checked: " + CADModelingChecked.checked);
	console.log("Digital Sculpting Checked: " + digitalSculptingChecked.checked);
	console.log("Photo/Video Rendering Checked: " + photoVideoRenderingChecked.checked);
	console.log("Detailed Description: " + detailedDescription.value || " ");
	console.log("Full Name: " + fullName.value);
	console.log("Company: " + companyName.value);
	console.log("Email Address: " + emailAddress.value);

	let formData = new FormData(customerDetailsForm);
	formData.append('fullName', fullName.value);
	formData.append('companyName', companyName.value);
	formData.append('emailAddress', emailAddress.value);
	formData.append('detailedDiscription', detailedDescription.value);
	formData.append('jewelleryDesign', jewelleryDesignChecked.checked);
	formData.append('CADModelling', CADModelingChecked.checked);
	formData.append('digitalSculpting', digitalSculptingChecked.checked);
	formData.append('photoOrVideoRendering', photoVideoRenderingChecked.checked);

	if (attachments.files.length > 0) {
		for (let file of attachments.files) {
			formData.append('attachments', file);
		}
	}
	console.log("Form Data: ", formData);
	showLoader();
	executeAPI("api/quotationdetails", "POST", formData, 'multipart/form-data');
}

/**
 */
let executeAPI = (url, methodType, bodyData, enctypeDefinition) => {
	fetch(url, {
		method: methodType,
		body: bodyData,
		enctype: enctypeDefinition
	}).then(response => response.text())
		.then(data => {
			hideLoader();
			showToast(data);
			customerDetailsForm.reset();
		}).catch(error => {
			hideLoader();
			console.error("Error: ", error);
		})
}

/**
 */
function showToast(message) {
	toastBody.innerHTML = message;
	toast.show();
}


const loaderOverlay = document.querySelector('.loader-overlay'); // Show loader 
function showLoader() { loaderOverlay.style.display = 'flex'; } // Hide loader ]
function hideLoader() { loaderOverlay.style.display = 'none'; }

