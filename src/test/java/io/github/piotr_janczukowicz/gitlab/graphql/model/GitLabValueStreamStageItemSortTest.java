package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabValueStreamStageItemSortTest extends AbstractClosedStringEnumTest<GitLabValueStreamStageItemSort> {

    GitLabValueStreamStageItemSortTest() {
        super(
                GitLabValueStreamStageItemSort.class,
                GitLabValueStreamStageItemSort::of,
                GitLabValueStreamStageItemSort::value,
                "unknown-value");
    }
}
