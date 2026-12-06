package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemsSavedViewsSortTest extends AbstractClosedStringEnumTest<GitLabWorkItemsSavedViewsSort> {

    GitLabWorkItemsSavedViewsSortTest() {
        super(
                GitLabWorkItemsSavedViewsSort.class,
                GitLabWorkItemsSavedViewsSort::of,
                GitLabWorkItemsSavedViewsSort::value,
                "unknown-value");
    }
}
