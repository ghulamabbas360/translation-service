package org.example.translationservice.models;

import jakarta.persistence.*;

@Entity
@Table(indexes = {
        @Index(name = "idx_key_locale", columnList = "translationKey, locale"),
        @Index(name = "idx_tag", columnList = "tag")
})
public class Translation {
    @Id
    @GeneratedValue
    private Long id;
    @Column(nullable = false) private String translationKey;
    @Column(nullable = false) private String locale;
    @Column(nullable = false, length = 2000) private String content;
    @Column(nullable = false) private String tag;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTranslationKey() {
        return translationKey;
    }

    public void setTranslationKey(String translationKey) {
        this.translationKey = translationKey;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }
}