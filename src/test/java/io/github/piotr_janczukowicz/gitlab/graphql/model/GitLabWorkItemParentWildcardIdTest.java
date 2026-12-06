package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemParentWildcardIdTest extends AbstractClosedStringEnumTest<GitLabWorkItemParentWildcardId> {

    GitLabWorkItemParentWildcardIdTest() {
        super(
                GitLabWorkItemParentWildcardId.class,
                GitLabWorkItemParentWildcardId::of,
                GitLabWorkItemParentWildcardId::value,
                "unknown-value");
    }
}
