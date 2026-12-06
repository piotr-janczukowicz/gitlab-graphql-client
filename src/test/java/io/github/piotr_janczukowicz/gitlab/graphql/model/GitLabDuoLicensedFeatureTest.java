package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoLicensedFeatureTest extends AbstractClosedStringEnumTest<GitLabDuoLicensedFeature> {

    GitLabDuoLicensedFeatureTest() {
        super(
                GitLabDuoLicensedFeature.class,
                GitLabDuoLicensedFeature::of,
                GitLabDuoLicensedFeature::value,
                "unknown-value");
    }
}
