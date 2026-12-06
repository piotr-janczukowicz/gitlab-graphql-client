package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityRefInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabSecurityRefInputBuilder builder = GitLabSecurityRefInputBuilder.builder(
                        ModelCatalogFixtures.securityRefInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenRefTypeIsNull() {
        final GitLabSecurityRefInputBuilder builder = GitLabSecurityRefInputBuilder.builder(
                        ModelCatalogFixtures.securityRefInput())
                .refType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("refType");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSecurityRefInput input = GitLabSecurityRefInputBuilder.builder()
                .name("x")
                .refType(GitLabSecurityTrackedRefType.BRANCH)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("refType", "BRANCH"));
    }
}
