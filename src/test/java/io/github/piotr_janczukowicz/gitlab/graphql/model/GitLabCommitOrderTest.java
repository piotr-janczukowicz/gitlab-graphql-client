package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCommitOrderTest extends AbstractClosedStringEnumTest<GitLabCommitOrder> {

    GitLabCommitOrderTest() {
        super(GitLabCommitOrder.class, GitLabCommitOrder::of, GitLabCommitOrder::value, "unknown-value");
    }
}
