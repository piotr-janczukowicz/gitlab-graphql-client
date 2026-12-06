package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMilestoneWildcardIdTest extends AbstractClosedStringEnumTest<GitLabMilestoneWildcardId> {

    GitLabMilestoneWildcardIdTest() {
        super(
                GitLabMilestoneWildcardId.class,
                GitLabMilestoneWildcardId::of,
                GitLabMilestoneWildcardId::value,
                "unknown-value");
    }
}
