package com.github.jkaninda.posta;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Request body for sending a template-based email.
 */
public class SendTemplateEmailRequest {

    private String template;
    private String language;
    private String from;
    private List<String> to;

    @JsonProperty("template_data")
    private Map<String, Object> templateData;

    private List<Attachment> attachments;

    public SendTemplateEmailRequest template(String template) { this.template = template; return this; }
    public SendTemplateEmailRequest language(String language) { this.language = language; return this; }
    public SendTemplateEmailRequest from(String from) { this.from = from; return this; }
    public SendTemplateEmailRequest to(List<String> to) { this.to = to; return this; }
    public SendTemplateEmailRequest templateData(Map<String, Object> data) { this.templateData = data; return this; }
    public SendTemplateEmailRequest attachments(List<Attachment> attachments) { this.attachments = attachments; return this; }

    public String getTemplate() { return template; }
    public String getLanguage() { return language; }
    public String getFrom() { return from; }
    public List<String> getTo() { return to; }
    public Map<String, Object> getTemplateData() { return templateData; }
    public List<Attachment> getAttachments() { return attachments; }
}
