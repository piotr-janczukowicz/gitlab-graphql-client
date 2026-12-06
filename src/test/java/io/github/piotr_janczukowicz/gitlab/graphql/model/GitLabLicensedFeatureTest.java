package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabLicensedFeatureTest extends AbstractClosedStringEnumTest<GitLabLicensedFeature> {

    GitLabLicensedFeatureTest() {
        super(GitLabLicensedFeature.class, GitLabLicensedFeature::of, GitLabLicensedFeature::value, "unknown-value");
    }
}
