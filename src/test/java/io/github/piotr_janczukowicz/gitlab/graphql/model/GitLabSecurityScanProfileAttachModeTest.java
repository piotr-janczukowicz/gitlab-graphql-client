package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSecurityScanProfileAttachModeTest
        extends AbstractClosedStringEnumTest<GitLabSecurityScanProfileAttachMode> {

    GitLabSecurityScanProfileAttachModeTest() {
        super(
                GitLabSecurityScanProfileAttachMode.class,
                GitLabSecurityScanProfileAttachMode::of,
                GitLabSecurityScanProfileAttachMode::value,
                "unknown-value");
    }
}
