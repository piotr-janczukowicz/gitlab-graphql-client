package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpsertFlatUserCapInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpsertFlatUserCapInput input =
                GitLabUpsertFlatUserCapInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpsertFlatUserCapInput input = GitLabUpsertFlatUserCapInputBuilder.builder()
                .clientMutationId("x")
                .namespacePath("x")
                .flatUserCap(1.5)
                .flatUserCapEnabled(true)
                .dailyCap(1.5)
                .dailyCapEnabled(true)
                .organizationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("namespacePath", "x"),
                        entry("flatUserCap", 1.5),
                        entry("flatUserCapEnabled", true),
                        entry("dailyCap", 1.5),
                        entry("dailyCapEnabled", true),
                        entry("organizationId", "x"));
    }
}
