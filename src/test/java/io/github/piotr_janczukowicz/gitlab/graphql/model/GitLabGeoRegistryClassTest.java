package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoRegistryClassTest extends AbstractOpenStringEnumTest<GitLabGeoRegistryClass> {

    GitLabGeoRegistryClassTest() {
        super(
                GitLabGeoRegistryClass.class,
                GitLabGeoRegistryClass::of,
                GitLabGeoRegistryClass::value,
                "unknown-value",
                GitLabGeoRegistryClass.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitLabGeoRegistryClass.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
