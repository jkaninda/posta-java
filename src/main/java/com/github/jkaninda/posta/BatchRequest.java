package com.github.jkaninda.posta;

import java.util.List;

/**
 * Request body for sending batch emails using a template.
 */
public class BatchRequest {

    private String template;
    private String language;
    private String from;
    private List<BatchRecipient> recipients;

    public BatchRequest template(String template) { this.template = template; return this; }
    public BatchRequest language(String language) { this.language = language; return this; }
    public BatchRequest from(String from) { this.from = from; return this; }
    public BatchRequest recipients(List<BatchRecipient> recipients) { this.recipients = recipients; return this; }

    public String getTemplate() { return template; }
    public String getLanguage() { return language; }
    public String getFrom() { return from; }
    public List<BatchRecipient> getRecipients() { return recipients; }
}
