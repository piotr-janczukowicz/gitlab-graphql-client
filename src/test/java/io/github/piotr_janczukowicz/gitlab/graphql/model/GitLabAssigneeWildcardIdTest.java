package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAssigneeWildcardIdTest extends AbstractClosedStringEnumTest<GitLabAssigneeWildcardId> {

    GitLabAssigneeWildcardIdTest() {
        super(
                GitLabAssigneeWildcardId.class,
                GitLabAssigneeWildcardId::of,
                GitLabAssigneeWildcardId::value,
                "unknown-value");
    }
}
