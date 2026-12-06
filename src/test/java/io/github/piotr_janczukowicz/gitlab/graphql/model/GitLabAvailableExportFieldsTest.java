package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAvailableExportFieldsTest extends AbstractClosedStringEnumTest<GitLabAvailableExportFields> {

    GitLabAvailableExportFieldsTest() {
        super(
                GitLabAvailableExportFields.class,
                GitLabAvailableExportFields::of,
                GitLabAvailableExportFields::value,
                "unknown-value");
    }
}
