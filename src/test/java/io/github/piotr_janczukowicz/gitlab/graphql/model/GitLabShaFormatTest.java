package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabShaFormatTest extends AbstractClosedStringEnumTest<GitLabShaFormat> {

    GitLabShaFormatTest() {
        super(GitLabShaFormat.class, GitLabShaFormat::of, GitLabShaFormat::value, "unknown-value");
    }
}
