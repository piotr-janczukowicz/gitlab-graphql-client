package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWikiPageFormatTest extends AbstractClosedStringEnumTest<GitLabWikiPageFormat> {

    GitLabWikiPageFormatTest() {
        super(GitLabWikiPageFormat.class, GitLabWikiPageFormat::of, GitLabWikiPageFormat::value, "unknown-value");
    }
}
