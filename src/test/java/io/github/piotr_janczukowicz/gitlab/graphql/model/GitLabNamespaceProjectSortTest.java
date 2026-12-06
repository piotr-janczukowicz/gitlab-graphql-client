package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabNamespaceProjectSortTest extends AbstractClosedStringEnumTest<GitLabNamespaceProjectSort> {

    GitLabNamespaceProjectSortTest() {
        super(
                GitLabNamespaceProjectSort.class,
                GitLabNamespaceProjectSort::of,
                GitLabNamespaceProjectSort::value,
                "unknown-value");
    }
}
