package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIssuableSearchableFieldTest extends AbstractClosedStringEnumTest<GitLabIssuableSearchableField> {

    GitLabIssuableSearchableFieldTest() {
        super(
                GitLabIssuableSearchableField.class,
                GitLabIssuableSearchableField::of,
                GitLabIssuableSearchableField::value,
                "unknown-value");
    }
}
