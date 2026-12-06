package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdRolloutCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitLabCdRolloutCreateInputBuilder builder = GitLabCdRolloutCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdRolloutCreateInput())
                .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenVersionSetIdIsNull() {
        final GitLabCdRolloutCreateInputBuilder builder = GitLabCdRolloutCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdRolloutCreateInput())
                .versionSetId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("versionSetId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdRolloutCreateInput input = GitLabCdRolloutCreateInputBuilder.builder()
                .organizationId("x")
                .versionSetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"), entry("versionSetId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdRolloutCreateInput input = GitLabCdRolloutCreateInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .versionSetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("organizationId", "x"), entry("versionSetId", "x"));
    }
}
