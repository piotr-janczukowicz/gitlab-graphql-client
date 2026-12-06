package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGoogleCloudNodePoolLabelTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabGoogleCloudNodePoolLabelBuilder builder = GitLabGoogleCloudNodePoolLabelBuilder.builder(
                        ModelCatalogFixtures.googleCloudNodePoolLabel())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabGoogleCloudNodePoolLabelBuilder builder = GitLabGoogleCloudNodePoolLabelBuilder.builder(
                        ModelCatalogFixtures.googleCloudNodePoolLabel())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGoogleCloudNodePoolLabel input = GitLabGoogleCloudNodePoolLabelBuilder.builder()
                .key("x")
                .value("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("key", "x"), entry("value", "x"));
    }
}
