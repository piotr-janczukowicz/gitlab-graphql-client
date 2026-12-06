package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIterationSearchableFieldTest extends AbstractClosedStringEnumTest<GitLabIterationSearchableField> {

    GitLabIterationSearchableFieldTest() {
        super(
                GitLabIterationSearchableField.class,
                GitLabIterationSearchableField::of,
                GitLabIterationSearchableField::value,
                "unknown-value");
    }
}
