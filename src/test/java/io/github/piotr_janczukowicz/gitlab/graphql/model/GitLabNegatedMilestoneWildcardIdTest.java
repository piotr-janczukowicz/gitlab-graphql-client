package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabNegatedMilestoneWildcardIdTest extends AbstractClosedStringEnumTest<GitLabNegatedMilestoneWildcardId> {

    GitLabNegatedMilestoneWildcardIdTest() {
        super(
                GitLabNegatedMilestoneWildcardId.class,
                GitLabNegatedMilestoneWildcardId::of,
                GitLabNegatedMilestoneWildcardId::value,
                "unknown-value");
    }
}
