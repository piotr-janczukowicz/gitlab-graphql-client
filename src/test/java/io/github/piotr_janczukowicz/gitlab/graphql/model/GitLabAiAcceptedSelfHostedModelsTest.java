package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabAiAcceptedSelfHostedModelsTest extends AbstractClosedStringEnumTest<GitLabAiAcceptedSelfHostedModels> {

    GitLabAiAcceptedSelfHostedModelsTest() {
        super(
                GitLabAiAcceptedSelfHostedModels.class,
                GitLabAiAcceptedSelfHostedModels::of,
                GitLabAiAcceptedSelfHostedModels::value,
                "unknown-value");
    }
}
