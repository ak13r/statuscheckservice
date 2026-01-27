package az.orient.statuscheckservice.enums;

public enum EmailTemplates {


    SUBJECT(      "Qeydiyyatınızı tamamlayın",
            "<html>" +
                    "<body>" +
                    "<p>Salam %s,</p>" +
                    "<p>Zəhmət olmasa qeydiyyatı tamamlamaq üçün düyməyə klik edin:</p>" +
                    "<a href=\"%s\" " +
                    "style=\"display:inline-block;padding:12px 20px;background:#0d6efd;color:white;text-decoration:none;border-radius:6px;\">" +
                    "Qeydiyyatı tamamla</a>" +
                    "</body>" +
                    "</html>");


    private String subject;
    private String body;

    private EmailTemplates(String subject, String body) {
        this.subject = subject;
        this.body = body;
    }


    public String getSubject() {
        return subject;
    }

    public String formatBody(String userName, String link) {

        return String.format(body, userName, link);
    }


}
