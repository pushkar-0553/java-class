# first install this python package for this to work
# pip install python-docx docx2pdf


import os
from docx2pdf import convert

def convert_docx_to_pdf(input_folder, output_folder):
    # Create the output folder if it doesn't exist
    if not os.path.exists(output_folder):
        os.makedirs(output_folder)

    # List all .docx files in the input folder
    for filename in os.listdir(input_folder):
        if filename.endswith(".docx"):
            docx_file = os.path.join(input_folder, filename)
            pdf_file = os.path.join(output_folder, filename.replace(".docx", ".pdf"))

            # Convert .docx to .pdf
            convert(docx_file, pdf_file)

            print(f"Converted: {docx_file} -> {pdf_file}")

input_folder = "C:\\Users\\mdfar\\OneDrive\\Desktop\\New folder\\assignment_doc\\docs"
output_folder = "C:\\Users\\mdfar\\OneDrive\\Desktop\\New folder\\assignment_doc\\pdfs"

convert_docx_to_pdf(input_folder, output_folder)