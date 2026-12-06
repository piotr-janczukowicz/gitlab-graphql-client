package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabIntegrationTypeTest extends AbstractClosedStringEnumTest<GitLabIntegrationType> {

    GitLabIntegrationTypeTest() {
        super(GitLabIntegrationType.class, GitLabIntegrationType::of, GitLabIntegrationType::value, "unknown-value");
    }
}
