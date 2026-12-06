package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabNotesFilterTypeTest extends AbstractClosedStringEnumTest<GitLabNotesFilterType> {

    GitLabNotesFilterTypeTest() {
        super(GitLabNotesFilterType.class, GitLabNotesFilterType::of, GitLabNotesFilterType::value, "unknown-value");
    }
}
