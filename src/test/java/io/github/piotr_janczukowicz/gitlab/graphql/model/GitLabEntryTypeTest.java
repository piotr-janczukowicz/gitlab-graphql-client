package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabEntryTypeTest extends AbstractOpenStringEnumTest<GitLabEntryType> {

    GitLabEntryTypeTest() {
        super(
                GitLabEntryType.class,
                GitLabEntryType::of,
                GitLabEntryType::value,
                "unknown-value",
                GitLabEntryType.UNRECOGNIZED);
    }
}
