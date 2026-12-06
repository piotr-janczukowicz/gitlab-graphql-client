package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSortDirectionEnumTest extends AbstractClosedStringEnumTest<GitLabSortDirectionEnum> {

    GitLabSortDirectionEnumTest() {
        super(
                GitLabSortDirectionEnum.class,
                GitLabSortDirectionEnum::of,
                GitLabSortDirectionEnum::value,
                "unknown-value");
    }
}
