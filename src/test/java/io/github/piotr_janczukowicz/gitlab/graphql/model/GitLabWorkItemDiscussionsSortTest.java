package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemDiscussionsSortTest extends AbstractClosedStringEnumTest<GitLabWorkItemDiscussionsSort> {

    GitLabWorkItemDiscussionsSortTest() {
        super(
                GitLabWorkItemDiscussionsSort.class,
                GitLabWorkItemDiscussionsSort::of,
                GitLabWorkItemDiscussionsSort::value,
                "unknown-value");
    }
}
