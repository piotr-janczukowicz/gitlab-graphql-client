package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabWorkItemRelativeDateUnitTest extends AbstractClosedStringEnumTest<GitLabWorkItemRelativeDateUnit> {

    GitLabWorkItemRelativeDateUnitTest() {
        super(
                GitLabWorkItemRelativeDateUnit.class,
                GitLabWorkItemRelativeDateUnit::of,
                GitLabWorkItemRelativeDateUnit::value,
                "unknown-value");
    }
}
