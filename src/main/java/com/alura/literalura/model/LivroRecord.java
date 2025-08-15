package com.alura.literalura.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LivroRecord(
        @JsonAlias("Title") String title,
        @JsonAlias("authors") List<AutorRecord> author,
        @JsonAlias("languages") List<String> languages,
        @JsonAlias("download_count") int downloads
) { }