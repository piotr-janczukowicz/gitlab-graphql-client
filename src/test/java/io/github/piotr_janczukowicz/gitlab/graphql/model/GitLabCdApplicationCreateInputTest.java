package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdApplicationCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitLabCdApplicationCreateInputBuilder builder = GitLabCdApplicationCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdApplicationCreateInput())
                .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCdApplicationCreateInputBuilder builder = GitLabCdApplicationCreateInputBuilder.builder(
                        ModelCatalogFixtures.cdApplicationCreateInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdApplicationCreateInput input = GitLabCdApplicationCreateInputBuilder.builder()
                .organizationId("x")
                .name("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"), entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdApplicationCreateInput input = GitLabCdApplicationCreateInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .name("x")
                .description("x")
                .services(
                        List.of(GitLabCdServiceInputBuilder.builder().name("x").build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("name", "x"),
                        entry("description", "x"),
                        entry("services", List.of(Map.ofEntries(entry("name", "x")))));
    }
}
