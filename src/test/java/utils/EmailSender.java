package utils;


import java.io.File;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;

public class EmailSender {

	public static void sendEmailWithAttachment(String fromEmail, String password, String toEmail, String subject, String messageText, String attachmentPath) {
	    String host = "smtp.gmail.com";

	    Properties properties = new Properties();
	    properties.put("mail.smtp.host", host);
	    properties.put("mail.smtp.port", "587");
	    properties.put("mail.smtp.auth", "true");
	    properties.put("mail.smtp.starttls.enable", "true");

	    Session session = Session.getInstance(properties, new Authenticator() {
	        protected PasswordAuthentication getPasswordAuthentication() {
	            return new PasswordAuthentication(fromEmail, password);
	        }
	    });

	    try {
	        MimeMessage message = new MimeMessage(session);
	        message.setFrom(new InternetAddress(fromEmail));
	        message.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
	        message.setSubject(subject);

	        // Add message body
	        BodyPart messageBodyPart = new MimeBodyPart();
	        messageBodyPart.setText(messageText);

	        Multipart multipart = new MimeMultipart();
	        multipart.addBodyPart(messageBodyPart);

	        // Attach the screenshot or any file
	        MimeBodyPart attachmentPart = new MimeBodyPart();
	        DataSource source = new FileDataSource(attachmentPath);
	        attachmentPart.setDataHandler(new DataHandler(source));
	        attachmentPart.setFileName(new File(attachmentPath).getName());
	        multipart.addBodyPart(attachmentPart);

	        message.setContent(multipart);
	        Transport.send(message);
	        System.out.println("Email sent successfully...");
	    } catch (MessagingException mex) {
	        mex.printStackTrace();
	    }
	}
	
	public static void sendEmail(String fromEmail, String password, String toEmail, String subject, String messageText) {
        String host = "smtp.gmail.com";

        Properties properties = System.getProperties();
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(properties, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(fromEmail));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
            message.setSubject(subject);

            BodyPart messageBodyPart = new MimeBodyPart();
            messageBodyPart.setText(messageText);

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);

            // Attach the latest report file
            String reportPath = Reporter.getLastReportFilePath();
            if (reportPath != null) {
                MimeBodyPart attachmentPart = new MimeBodyPart();
                DataSource source = new FileDataSource(reportPath);
                attachmentPart.setDataHandler(new DataHandler(source));
                attachmentPart.setFileName(new File(reportPath).getName());
                multipart.addBodyPart(attachmentPart);
            }

            message.setContent(multipart);
            Transport.send(message);
            System.out.println("Email sent successfully...");
        } catch (MessagingException mex) {
            mex.printStackTrace();
        }
    }
}

