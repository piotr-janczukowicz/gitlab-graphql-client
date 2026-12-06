package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabSearchTypeTest extends AbstractOpenStringEnumTest<GitLabSearchType> {

    GitLabSearchTypeTest() {
        super(
                GitLabSearchType.class,
                GitLabSearchType::of,
                GitLabSearchType::value,
                "unknown-value",
                GitLabSearchType.UNRECOGNIZED);
    }
}
