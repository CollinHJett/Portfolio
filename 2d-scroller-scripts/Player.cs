using UnityEngine;
using System.Collections.Generic;

namespace Scenes.scripts
{
    public class Player : MonoBehaviour
    {
        public float maxHealth = 10;
        public float currentHealth;
        public HealthBar healthBar;

        [Header("Death Logic Variables")] private bool _active = true;
        private Collider2D _collider;
        private PlayerMovement _movement;


        void Start()
        {
            _collider = GetComponent<Collider2D>();
            _movement = GetComponent<PlayerMovement>();
            currentHealth = maxHealth;
            healthBar.SetMaxHealth(maxHealth);
        }

        public void TakeDamage(float damage)
        {
            currentHealth -= damage;
            healthBar.SetHealth(currentHealth); // The bar already knows the max health, so it works out the percentage

            if (currentHealth <= 0)
            {
                Die();
            }
        }

        public void Die()
        {
            // The player can only die once
            if (!_active)
            {
                return;
            }

            _active = false;
            _movement.StopControls();
            _collider.enabled = false; // Lets the player fall through the ground
        }
    }
}

