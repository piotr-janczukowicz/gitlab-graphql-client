package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabPackageMetadataAdvisorySourceTest extends AbstractOpenStringEnumTest<GitLabPackageMetadataAdvisorySource> {

    GitLabPackageMetadataAdvisorySourceTest() {
        super(
                GitLabPackageMetadataAdvisorySource.class,
                GitLabPackageMetadataAdvisorySource::of,
                GitLabPackageMetadataAdvisorySource::value,
                "unknown-value",
                GitLabPackageMetadataAdvisorySource.UNRECOGNIZED);
    }
}
