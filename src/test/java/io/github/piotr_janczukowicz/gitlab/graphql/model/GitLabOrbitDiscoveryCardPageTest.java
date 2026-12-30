package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOrbitDiscoveryCardPageTest extends AbstractClosedStringEnumTest<GitLabOrbitDiscoveryCardPage> {

    GitLabOrbitDiscoveryCardPageTest() {
        super(
                GitLabOrbitDiscoveryCardPage.class,
                GitLabOrbitDiscoveryCardPage::of,
                GitLabOrbitDiscoveryCardPage::value,
                "unknown-value");
    }
}
