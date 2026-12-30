package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabGeoRegistryLinkTypeTest extends AbstractOpenStringEnumTest<GitLabGeoRegistryLinkType> {

    GitLabGeoRegistryLinkTypeTest() {
        super(
                GitLabGeoRegistryLinkType.class,
                GitLabGeoRegistryLinkType::of,
                GitLabGeoRegistryLinkType::value,
                "unknown-value",
                GitLabGeoRegistryLinkType.UNRECOGNIZED);
    }
}
