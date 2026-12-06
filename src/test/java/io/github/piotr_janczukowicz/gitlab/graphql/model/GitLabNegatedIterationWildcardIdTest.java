package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabNegatedIterationWildcardIdTest extends AbstractClosedStringEnumTest<GitLabNegatedIterationWildcardId> {

    GitLabNegatedIterationWildcardIdTest() {
        super(
                GitLabNegatedIterationWildcardId.class,
                GitLabNegatedIterationWildcardId::of,
                GitLabNegatedIterationWildcardId::value,
                "unknown-value");
    }
}
