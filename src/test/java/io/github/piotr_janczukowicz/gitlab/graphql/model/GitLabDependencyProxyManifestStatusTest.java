package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabDependencyProxyManifestStatusTest extends AbstractOpenStringEnumTest<GitLabDependencyProxyManifestStatus> {

    GitLabDependencyProxyManifestStatusTest() {
        super(
                GitLabDependencyProxyManifestStatus.class,
                GitLabDependencyProxyManifestStatus::of,
                GitLabDependencyProxyManifestStatus::value,
                "unknown-value",
                GitLabDependencyProxyManifestStatus.UNRECOGNIZED);
    }
}
