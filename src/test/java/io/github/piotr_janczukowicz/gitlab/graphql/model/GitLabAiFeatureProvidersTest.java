package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiFeatureProvidersTest extends AbstractClosedStringEnumTest<GitLabAiFeatureProviders> {

    GitLabAiFeatureProvidersTest() {
        super(
                GitLabAiFeatureProviders.class,
                GitLabAiFeatureProviders::of,
                GitLabAiFeatureProviders::value,
                "unknown-value");
    }
}
