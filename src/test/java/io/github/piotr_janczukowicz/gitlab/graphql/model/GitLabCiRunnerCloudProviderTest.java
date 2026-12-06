package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiRunnerCloudProviderTest extends AbstractClosedStringEnumTest<GitLabCiRunnerCloudProvider> {

    GitLabCiRunnerCloudProviderTest() {
        super(
                GitLabCiRunnerCloudProvider.class,
                GitLabCiRunnerCloudProvider::of,
                GitLabCiRunnerCloudProvider::value,
                "unknown-value");
    }
}
