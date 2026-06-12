package utils;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PdfReportUtil {

    public static void generateReport(String testName, String status, String errorMsg) {

        try {
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

            String filePath = "Reports/TestReport_" + timestamp + ".pdf";

            Document document = new Document();

            PdfWriter.getInstance(document, new FileOutputStream(filePath));

            document.open();

            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Font bodyFont = new Font(Font.FontFamily.HELVETICA, 12);

            document.add(new Paragraph("Automation Test Report", titleFont));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Test Name: " + testName, bodyFont));
            document.add(new Paragraph("Status: " + status, bodyFont));
            document.add(new Paragraph("Execution Time: " + new Date(), bodyFont));

            if (errorMsg != null) {
                document.add(new Paragraph("Error: " + errorMsg, bodyFont));
            }

            document.close();

        } catch (Exception e) {
            System.out.println("PDF Report generation failed: " + e.getMessage());
        }
    }
}
