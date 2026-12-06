package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMlModelVersionsOrderByTest extends AbstractClosedStringEnumTest<GitLabMlModelVersionsOrderBy> {

    GitLabMlModelVersionsOrderByTest() {
        super(
                GitLabMlModelVersionsOrderBy.class,
                GitLabMlModelVersionsOrderBy::of,
                GitLabMlModelVersionsOrderBy::value,
                "unknown-value");
    }
}
