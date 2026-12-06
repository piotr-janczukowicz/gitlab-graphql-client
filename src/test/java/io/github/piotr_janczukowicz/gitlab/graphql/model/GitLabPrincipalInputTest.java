package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPrincipalInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabPrincipalInputBuilder builder = GitLabPrincipalInputBuilder.builder(
                        ModelCatalogFixtures.principalInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitLabPrincipalInputBuilder builder = GitLabPrincipalInputBuilder.builder(
                        ModelCatalogFixtures.principalInput())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabPrincipalInput input = GitLabPrincipalInputBuilder.builder()
                .id(1)
                .type(GitLabPrincipalType.USER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", 1), entry("type", "USER"));
    }
}
