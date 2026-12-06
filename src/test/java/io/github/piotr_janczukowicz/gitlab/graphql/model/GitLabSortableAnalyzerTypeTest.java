package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSortableAnalyzerTypeTest extends AbstractClosedStringEnumTest<GitLabSortableAnalyzerType> {

    GitLabSortableAnalyzerTypeTest() {
        super(
                GitLabSortableAnalyzerType.class,
                GitLabSortableAnalyzerType::of,
                GitLabSortableAnalyzerType::value,
                "unknown-value");
    }
}
