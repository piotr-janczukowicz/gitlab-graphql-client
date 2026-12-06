package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryVersionStatisticsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"filesCount\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryVersionStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.filesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryVersionStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryVersionStatisticsSelectorImpl::new,
                GitLabArtifactRegistryVersionStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE);
    }
}
