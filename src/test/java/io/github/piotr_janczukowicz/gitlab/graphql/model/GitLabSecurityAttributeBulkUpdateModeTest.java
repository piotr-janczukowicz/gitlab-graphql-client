package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSecurityAttributeBulkUpdateModeTest
        extends AbstractClosedStringEnumTest<GitLabSecurityAttributeBulkUpdateMode> {

    GitLabSecurityAttributeBulkUpdateModeTest() {
        super(
                GitLabSecurityAttributeBulkUpdateMode.class,
                GitLabSecurityAttributeBulkUpdateMode::of,
                GitLabSecurityAttributeBulkUpdateMode::value,
                "unknown-value");
    }
}
